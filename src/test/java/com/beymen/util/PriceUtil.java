package com.beymen.util;

import java.math.BigDecimal;
import java.text.Normalizer;

public final class PriceUtil {
    private PriceUtil() {}

    public static BigDecimal parseTrPrice(String raw) {
        if (raw == null) throw new IllegalArgumentException("Price text is null");
        String s = Normalizer.normalize(raw, Normalizer.Form.NFKC)
                .replaceAll("[^0-9,\\.]", "")
                .replaceAll("\\.", "")
                .replace(',', '.');
        if (s.isBlank()) throw new IllegalArgumentException("Empty price after cleanup: " + raw);
        return new BigDecimal(s);
    }
}
