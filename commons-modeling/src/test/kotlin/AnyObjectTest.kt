import org.junit.jupiter.api.Test;
import org.atlanmod.commons.modeling.core.AnyObject

import org.atlanmod.commons.modeling.core.OCLAny
import org.atlanmod.commons.modeling.core.collections.ArrayCollections
import org.atlanmod.commons.modeling.core.collections.ArraySequence

var factory = ArrayCollections;

class AnyObjectTest {

    // asSequence should return a Sequence containing the instance
    @Test
    fun as_sequence_should_return_sequence_containing_instance() {
        val anyObject = AnyObject();
        assert(anyObject.asSequence().includes(anyObject));
    }

    @Test
    fun as_set_should_return_set_containing_instance() {
        val anyObject = AnyObject();
        assert(anyObject.asSet().includes(anyObject));
    }
}
