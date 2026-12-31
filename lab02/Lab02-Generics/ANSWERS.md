# Lab 02 - Answers

Compiler messages are from `javac` 25. Eclipse words some of them differently.

## In the lab

**Part 1.** Which line fails, and is it at compile time or at run time?

- My prediction: THe run would crash due to wrong casting 
- What happened: The program compiled, printed `Name: Sara`, and then crashed at run time on line 12, `String second = (String) grade.get();`:

  ```
  Exception in thread "main" java.lang.ClassCastException: class java.lang.Integer cannot be cast to class java.lang.String
  ```

  `get` returned an `Object`, so the compiler had to trust the cast. With `Box<T>` and the casts removed, the same mistake is reported at compile time, before the program runs:

  ```
  Part1.java:12: error: incompatible types: Integer cannot be converted to String
  ```

**Part 3.** What does the compiler say when `max` has no bound, and why?

```
Stats.java:14: error: cannot find symbol
            if (item.compareTo(largest) > 0) {
                    ^
  symbol:   method compareTo(T)
  location: variable item of type T
  where T is a type-variable:
    T extends Object declared in method <T>max(List<T>)
```

The compiler is right. Without a bound, `T` can be any type, so only the methods of `Object` are sure to exist, and `compareTo` is not one of them. Writing `<T extends Comparable<T>>` promises that every `T` can be compared with another `T`.

**Part 4.** Why does Java refuse to pass a `List<Integer>` to `sum(List<Number>)`?

- My prediction: Because Int is sub type of Num.
- After the experiment: It does not compile:

  ```
  Part4Check.java:13: error: incompatible types: List<Integer> cannot be converted to List<Number>
  ```

  `Integer` is a subclass of `Number`, but `List<Integer>` is not a subtype of `List<Number>`. If Java allowed the call, `numbers.add(3.14)` inside `sum` would put a `Double` into the caller's `List<Integer>`. The caller would later read it as an `Integer` and crash.

  With `List<? extends Number>` the call is safe, because the method can read each item as a `Number` but cannot add one. Adding `numbers.add(3.14)` now gives:

  ```
  Stats.java:26: error: incompatible types: double cannot be converted to CAP#1
    where CAP#1 is a fresh type-variable:
      CAP#1 extends Number from capture of ? extends Number
  ```

  `CAP#1` is the compiler's name for "some unknown subclass of Number". It might not be `Double`, so the compiler refuses.

## At home

**Q1.** Compiler message for the wrongly ordered pipeline, and what it means:

I tried `begin.then(s -> s.length()).then(s -> s.trim())`:

```
error: cannot find symbol
        begin.then(s -> s.length()).then(s -> s.trim());
                                               ^
  symbol:   method trim()
  location: variable s of type Integer
```

After the `length` step the pipeline's output type is `Integer`, so the next step receives an `Integer`. `Integer` has no `trim` method, so the compiler rejects the step before the program ever runs.

**Q2.** Why does `then` need its own type parameter `S`? Why is `R` not enough?

`R` is the output type of the current pipeline, and it is already fixed when `then` is called. The new step can produce a different type, for example `String` to `Integer`, and that type is only known at the call. `S` is the name for it. With only `R`, every step would have to keep the same type.

**Q3.** What would go wrong if `then` changed the current pipeline and returned `this`?

Two pipelines built from the same base would affect each other. For example, if `base` adds 1, then `doubled = base.then(n -> n * 2)` and `text = base.then(n -> "#" + n)` would all be the same object, so `base.execute(5)` would return `"#12"` instead of 6. The types would also be wrong: `base` is declared as `Pipeline<Integer, Integer>`, but it would now produce a `String`.

**Q4.** The `List<Transformer<?, ?>>` design: where is a cast needed, and what is lost?

A cast is needed in `execute`: each step must be cast, for example to `Transformer<Object, Object>`, before it can be given a value, and the final result must be cast to `R`. The `?` forgets the input and output type of each step, so the compiler can no longer check that one step's output fits the next step's input. A mistake inside the list would only appear at run time as a `ClassCastException`.


