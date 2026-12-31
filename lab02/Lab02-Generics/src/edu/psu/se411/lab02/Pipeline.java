package edu.psu.se411.lab02;

import java.util.List;

public class Pipeline<T, R> {

    private final Transformer<T, R> steps;

    private Pipeline(Transformer<T, R> steps) {
        this.steps = steps;
    }

    public static <T> Pipeline<T, T> start() {
        return new Pipeline<>(input -> input);
    }

    public <S> Pipeline<T, S> then(Transformer<? super R, ? extends S> step) {
        return new Pipeline<>(input -> step.transform(steps.transform(input)));
    }

    public R execute(T input) {
        return steps.transform(input);
    }

    public List<R> executeAll(List<? extends T> inputs) {
        return inputs.stream().map(this::execute).toList();
    }
}
