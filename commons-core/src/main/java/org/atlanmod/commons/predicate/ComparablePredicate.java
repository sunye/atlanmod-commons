package org.atlanmod.commons.predicate;

@SuppressWarnings("PMD.GenericsNaming")
public class ComparablePredicate<Myself extends ComparablePredicate<Myself, T>, T extends Comparable>
        extends ObjectPredicate<Myself, T>{

    public ComparablePredicate(PredicateContext context, T value) {
        super(context, value);
    }

    public Myself isGreaterThan(T other) {
        boolean expected = this.value.compareTo(other) > 0;
        if(!expected) {
            context.send(PATTERN, value, "greater than", other);
        }
        return me();
    }

    public Myself isGreaterThanOrEqualTo(T other) {
        boolean expected = this.value.compareTo(other) >= 0;
        if(!expected) {
            context.send(PATTERN, value, "greater than", other);
        }
        return me();
    }

    public Myself isLessThan(T other) {
        boolean expected = this.value.compareTo(other) < 0;
        if(!expected) {
            context.send(PATTERN, value, "less than", other);
        }
        return me();
    }

    public Myself isLessThanOrEqualTo(T other) {
        boolean expected = this.value.compareTo(other) <= 0;
        if(!expected) {
            context.send(PATTERN, value, "less or equal to", other);
        }
        return me();
    }

    public Myself isEqualTo(T other) {
        boolean expected = this.value.compareTo(other) == 0;
        if(!expected) {
            context.send(PATTERN, value, "equal to", other);
        }
        return me();
    }
}
