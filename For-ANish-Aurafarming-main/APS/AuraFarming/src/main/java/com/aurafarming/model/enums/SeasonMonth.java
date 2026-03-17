package com.aurafarming.model.enums;

public enum SeasonMonth {
    BAISAKH("Baisakh", "Apr-May"),
    JESTHA("Jestha", "May-Jun"),
    ASHADH("Ashadh", "Jun-Jul"),
    SHRAWAN("Shrawan", "Jul-Aug"),
    BHADRA("Bhadra", "Aug-Sep"),
    ASHWIN("Ashwin", "Sep-Oct"),
    KARTIK("Kartik", "Oct-Nov"),
    MANGSIR("Mangsir", "Nov-Dec"),
    POUSH("Poush", "Dec-Jan"),
    MAGH("Magh", "Jan-Feb"),
    FALGUN("Falgun", "Feb-Mar"),
    CHAITRA("Chaitra", "Mar-Apr");

    private final String nepaliTransliteration;
    private final String englishEquivalent;

    SeasonMonth(String nepaliTransliteration, String englishEquivalent) {
        this.nepaliTransliteration = nepaliTransliteration;
        this.englishEquivalent = englishEquivalent;
    }

    @Override
    public String toString() {
        return nepaliTransliteration + " [" + englishEquivalent + "]";
    }
}
