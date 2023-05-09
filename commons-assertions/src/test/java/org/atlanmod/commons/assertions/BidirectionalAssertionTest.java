package org.atlanmod.commons.assertions;


import org.junit.jupiter.api.Test;

import static org.atlanmod.commons.assertions.Assertion.assertThat;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class BidirectionalAssertionTest {

    @Test
    public void testEnsureHandshakeWith(){
        String test1 = "Hello";
        BidirectionalWrapper test = new BidirectionalWrapper(test1);
        String test2 = "Hello";
        BidirectionalWrapper test3 = new BidirectionalWrapper(test1);
        test.set(test3);





    }
}