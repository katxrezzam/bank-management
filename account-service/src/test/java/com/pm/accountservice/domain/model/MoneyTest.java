package com.pm.accountservice.domain.model;

import com.pm.accountservice.domain.model.exception.DifferentCurrencyException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MoneyTest {
    @Test
    void shouldAddSameCurrency() {
        Money a = new Money(new BigDecimal("10"), Currency.PEN);
        Money b = new Money(new BigDecimal("5"), Currency.PEN);

        assertEquals(new Money(new BigDecimal("15"), Currency.PEN), a.add(b));
    }

    @Test
    void shouldThrowWhenAddingDifferentCurrency() {
        Money a = new Money(new BigDecimal("10"), Currency.PEN);
        Money b = new Money(new BigDecimal("5"), Currency.USD);

        assertThrows(DifferentCurrencyException.class, () -> a.add(b));
    }
}
