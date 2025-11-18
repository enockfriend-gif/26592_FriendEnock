package enock26592.q3;

import enock26592.common.ValidationUtils;

import java.time.LocalDate;

final class TaxValidation {

    private TaxValidation() {
    }

    static void require(boolean condition, String message) {
        if (!condition) {
            throw new TaxDataException(message);
        }
    }

    static void requireId(long id) {
        try {
            ValidationUtils.requireId(id, "Id");
        } catch (IllegalArgumentException ex) {
            throw new TaxDataException(ex.getMessage());
        }
    }

    static void requireDate(LocalDate date, String field) {
        try {
            ValidationUtils.requireDate(date, field);
        } catch (IllegalArgumentException ex) {
            throw new TaxDataException(ex.getMessage());
        }
    }

    static void requireEmail(String email, String field) {
        try {
            ValidationUtils.requireEmail(email, field);
        } catch (IllegalArgumentException ex) {
            throw new TaxDataException(ex.getMessage());
        }
    }

    static void requireTin(String tin, int digits, String field) {
        try {
            ValidationUtils.requireTin(tin, digits, field);
        } catch (IllegalArgumentException ex) {
            throw new TaxDataException(ex.getMessage());
        }
    }

    static void requireNonBlank(String value, String field) {
        try {
            ValidationUtils.requireNonBlank(value, field);
        } catch (IllegalArgumentException ex) {
            throw new TaxDataException(ex.getMessage());
        }
    }

    static void requirePositive(double value, String field) {
        try {
            ValidationUtils.requirePositiveNumber(value, field);
        } catch (IllegalArgumentException ex) {
            throw new TaxDataException(ex.getMessage());
        }
    }

    static void requireNonNegative(double value, String field) {
        if (value < 0) {
            throw new TaxDataException(field + " must be non-negative");
        }
    }

    public static void requireAlphaNumeric(String code, String categoryCode) {
    }
}




