package org.atlanmod.commons.assertions;

import java.util.Objects;

public class ObjectAssertion<Myself extends ObjectAssertion, T> extends Assertion implements ObjectAssertionInterface<Myself, T> {

    private T value;

    ObjectAssertion(T obj)
    {
        super();
        value = obj;
    }

    public static ObjectAssertion assertThat(Object actual) {



        Assertion.assertion = new ObjectAssertion<ObjectAssertion,Object>(actual);

        try {
            assertion.lock.acquire();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        return  (ObjectAssertion) Assertion.assertion;
    }

    @Override
    public boolean check()
    {
        return check;
    }

    @Override
    public Myself isNotNull()
    {
        if(Objects.isNull(value))
        {
            check = false;
            message += String.format(PATTERN, "null", "non null", "");
        }

        return me();
    }

    @Override
    public Myself isNull()
    {
        if(Objects.nonNull(value))
        {
            check = false;
            message += String.format(PATTERN, value, "null", "");
        }

        return me();
    }

    @Override
    public Myself isInstanceOf(Class<T> expected)
    {
        if(!Objects.equals(value.getClass(), expected))
        {
            check = false;
            message += String.format("\nExpecting %s to an instance of %s , but it is an instance of (%s)", value, expected.getClass().getName(), value.getClass().getName());
        }

        return me();
    }

    @Override
    public Myself isSameInstanceAs(T other)
    {
        if(value != other)
        {
            check = false;
            message += String.format(PATTERN, value, other, "");
        }

        return me();
    }


    @Override
    public Myself isEqualTo(T expected)
    {
        if(!value.equals(expected))
        {
            check = false;
            message += String.format(PATTERN, value, expected, "");
        }

        return me();
    }

    @Override
    public Myself isNotEqualTo(T expected)
    {
        if(value.equals(expected))
        {
            check = false;
            message += String.format("\nExpecting value (%s) to be different than %s (%s)", value, expected, "");
        }

        return me();
    }


    private Myself me()
    {
        return (Myself) this;
    }
}
