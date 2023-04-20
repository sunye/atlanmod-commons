package org.atlanmod.commons.assertions;

public class IntAssertion extends Assertion implements IntAssertionInterface {

    private int value;

   IntAssertion(int actual)
   {
       super();
       value = actual;
   }

    @Override
    public IntAssertionInterface assertThat(int actual) {



        Assertion.assertion = new IntAssertion(actual);

        try {
            assertion.lock.acquire();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        return  (IntAssertion) Assertion.assertion;
    }

    @Override
    public IntAssertionInterface isEqualTo(int expected) {
        if (value != expected)
        {
            check = false;
            message += String.format(PATTERN, value, expected, "" );
        }
        return this;
    }

    @Override
    public IntAssertionInterface isNotEqualTo(int expected) {
       if (value == expected)
       {
           check = false;
           message += String.format("\nExpecting value (%s) not to be %s (%s)", value, expected, "" );
       }

        return this;
    }

    @Override
    public IntAssertionInterface isGreaterThan(int other) {
        if(!(value > other))
        {
            check = false;
            message += String.format("\nExpecting value (%s) to be strictly greater than %s (%s)", value, other, "" );
        }
        return this;
    }

    @Override
    public IntAssertionInterface isLessThan(int other) {
        if (!(value < other))
        {
            check = false;
            message += String.format("\nExpecting value (%s) to be strictly less than %s (%s)", value, other, "" );
        }
        return this;
    }

    @Override
    public IntAssertionInterface isGreaterOrEqualThan(int other) {
        if(!(value >= other))
        {
            check = false;
            message += String.format("\nExpecting value (%s) to be greater or equal to %s (%s)", value, other, "" );
        }
        return this;
    }

    @Override
    public IntAssertionInterface isLessOrEqualThan(int other) {
       if (! (value <= other))
       {
           check = false;
           message += String.format("\nExpecting value (%s) to be less or equal to %s (%s)", value, other, "" );
       }
        return this;
    }

    @Override
    public IntAssertionInterface isIn(int lowerBound, int upperBound) {
        if (!(value >= lowerBound && value <=upperBound))
        {
            check = false;
            message += String.format("\nExpecting value (%s) to be between %s and %s", value, lowerBound, upperBound );
        }
        return this;
    }

    @Override
    public IntAssertionInterface isNotIn(int lowerBound, int upperBound) {
       if ((value >= lowerBound && value <=upperBound))
       {
           check = false;
           message += String.format("\nExpecting value (%s) to not be between %s and %s", value, lowerBound, upperBound );
       }

        return this;
    }
}
