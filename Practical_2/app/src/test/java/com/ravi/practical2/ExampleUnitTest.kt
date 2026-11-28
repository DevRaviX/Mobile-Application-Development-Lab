package com.ravi.practical2

import com.ravi.practical2.model.RestaurantFormState
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {
    @Test
    fun validateForm_rejectsBlankAndAcceptsValidInput() {
        val emptyState = RestaurantFormState()
        val (emptyValid, _) = emptyState.validate()
        assertFalse(emptyValid)

        val validState = RestaurantFormState(
            name = "The Spice Route",
            address = "Sector 17, Kurukshetra",
            phone = "9876543210",
            costForTwo = "650"
        )
        val (isValid, _) = validState.validate()
        assertTrue(isValid)
    }
}
