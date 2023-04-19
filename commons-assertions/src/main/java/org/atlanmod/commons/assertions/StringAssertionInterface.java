package org.atlanmod.commons.assertions;

import java.util.regex.Pattern;

public interface StringAssertionInterface extends ComparableAssertionInterface<StringAssertionInterface, String>{


    public StringAssertionInterface ignoringCase();
    public StringAssertionInterface contains(String substring);
    public StringAssertionInterface startsWith(String start);
    public StringAssertionInterface endsWith(String ends);
    public StringAssertionInterface doesNotStartWith(String start);
    public StringAssertionInterface DoesNotEndWith(String ends);
    public StringAssertionInterface matches(Pattern regularExpression);
    public StringAssertionInterface matches(String regularExpression);
    public StringAssertionInterface DoesNotMatch(Pattern regularExpression);
    public StringAssertionInterface DoesNotMatch(String regularExpression);
    public StringAssertionInterface isEmpty();
    public StringAssertionInterface isNotEmpty();
    public StringAssertionInterface hasLength(int length);
    public StringAssertionInterface hasLength(long length);

}
