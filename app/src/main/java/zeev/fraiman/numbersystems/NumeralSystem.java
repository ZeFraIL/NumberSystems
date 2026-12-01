package zeev.fraiman.numbersystems;

import android.content.Context;

public enum NumeralSystem {
    BIN(R.string.bin_label),
    OCT(R.string.oct_label),
    DEC(R.string.dec_label),
    HEX(R.string.hex_label),
    ROMAN(R.string.roman_label),
    GEMATRIA(R.string.gematria_label);

    private final int nameResId;

    NumeralSystem(int nameResId) {
        this.nameResId = nameResId;
    }

    public int getNameResId() {
        return nameResId;
    }

    public String getDisplayName(Context context) {
        return context.getString(nameResId);
    }
}
