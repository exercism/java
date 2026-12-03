import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

public class VariableLengthQuantityTest {

    private VariableLengthQuantity variableLengthQuantity;

    @BeforeEach
    public void setUp() {
        variableLengthQuantity = new VariableLengthQuantity();
    }

    @Test
    @DisplayName("Encode a series of integers, producing a series of bytes. -> zero")
    public void encodeASeriesOfIntegersProducingASeriesOfBytesZero() {

        assertThat(variableLengthQuantity.encode(List.of(0x0L)))
                .isEqualTo(List.of("0x0"));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Encode a series of integers, producing a series of bytes. -> arbitrary single byte")
    public void encodeASeriesOfIntegersProducingASeriesOfBytesArbitrarySingleByte() {

        assertThat(variableLengthQuantity.encode(List.of(0x40L)))
                .isEqualTo(List.of("0x40"));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Encode a series of integers, producing a series of bytes. -> largest single byte")
    public void encodeASeriesOfIntegersProducingASeriesOfBytesLargestSingleByte() {

        assertThat(variableLengthQuantity.encode(List.of(0x7fL)))
                .isEqualTo(List.of("0x7f"));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Encode a series of integers, producing a series of bytes. -> smallest double byte")
    public void encodeASeriesOfIntegersProducingASeriesOfBytesSmallestDoubleByte() {

        assertThat(variableLengthQuantity.encode(List.of(0x80L)))
                .isEqualTo(List.of("0x81", "0x0"));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Encode a series of integers, producing a series of bytes. -> arbitrary double byte")
    public void encodeASeriesOfIntegersProducingASeriesOfBytesArbitraryDoubleByte() {

        assertThat(variableLengthQuantity.encode(List.of(0x2000L)))
                .isEqualTo(List.of("0xc0", "0x0"));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Encode a series of integers, producing a series of bytes. -> largest double byte")
    public void encodeASeriesOfIntegersProducingASeriesOfBytesLargestDoubleByte() {

        assertThat(variableLengthQuantity.encode(List.of(0x3fffL)))
                .isEqualTo(List.of("0xff", "0x7f"));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Encode a series of integers, producing a series of bytes. -> smallest triple byte")
    public void encodeASeriesOfIntegersProducingASeriesOfBytesSmallestTripleByte() {

        assertThat(variableLengthQuantity.encode(List.of(0x4000L)))
                .isEqualTo(List.of("0x81", "0x80", "0x0"));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Encode a series of integers, producing a series of bytes. -> arbitrary triple byte")
    public void encodeASeriesOfIntegersProducingASeriesOfBytesArbitraryTripleByte() {

        assertThat(variableLengthQuantity.encode(List.of(0x100000L)))
                .isEqualTo(List.of("0xc0", "0x80", "0x0"));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Encode a series of integers, producing a series of bytes. -> largest triple byte")
    public void encodeASeriesOfIntegersProducingASeriesOfBytesLargestTripleByte() {

        assertThat(variableLengthQuantity.encode(List.of(0x1fffffL)))
                .isEqualTo(List.of("0xff", "0xff", "0x7f"));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Encode a series of integers, producing a series of bytes. -> smallest quadruple byte")
    public void encodeASeriesOfIntegersProducingASeriesOfBytesSmallestQuadrupleBy() {

        assertThat(variableLengthQuantity.encode(List.of(0x200000L)))
                .isEqualTo(List.of("0x81", "0x80", "0x80", "0x0"));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Encode a series of integers, producing a series of bytes. -> arbitrary quadruple byte")
    public void encodeASeriesOfIntegersProducingASeriesOfBytesArbitraryQuadrupleB() {

        assertThat(variableLengthQuantity.encode(List.of(0x8000000L)))
                .isEqualTo(List.of("0xc0", "0x80", "0x80", "0x0"));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Encode a series of integers, producing a series of bytes. -> largest quadruple byte")
    public void encodeASeriesOfIntegersProducingASeriesOfBytesLargestQuadrupleByt() {

        assertThat(variableLengthQuantity.encode(List.of(0xfffffffL)))
                .isEqualTo(List.of("0xff", "0xff", "0xff", "0x7f"));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Encode a series of integers, producing a series of bytes. -> smallest quintuple byte")
    public void encodeASeriesOfIntegersProducingASeriesOfBytesSmallestQuintupleBy() {

        assertThat(variableLengthQuantity.encode(List.of(0x10000000L)))
                .isEqualTo(List.of(
                "0x81",
                "0x80",
                "0x80",
                "0x80",
                "0x0"
        ));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Encode a series of integers, producing a series of bytes. -> arbitrary quintuple byte")
    public void encodeASeriesOfIntegersProducingASeriesOfBytesArbitraryQuintupleB() {

        assertThat(variableLengthQuantity.encode(List.of(0xff000000L)))
                .isEqualTo(List.of(
                "0x8f",
                "0xf8",
                "0x80",
                "0x80",
                "0x0"
        ));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Encode a series of integers, producing a series of bytes. -> maximum "
            + "32-bit integer input")
    public void encodeASeriesOfIntegersProducingASeriesOfBytesMaximum32BitInteger() {

        assertThat(variableLengthQuantity.encode(List.of(0xffffffffL)))
                .isEqualTo(List.of(
                "0x8f",
                "0xff",
                "0xff",
                "0xff",
                "0x7f"
        ));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Encode a series of integers, producing a series of bytes. -> two single-byte values")
    public void encodeASeriesOfIntegersProducingASeriesOfBytesTwoSingleByteValues() {

        assertThat(variableLengthQuantity.encode(List.of(0x40L, 0x7fL)))
                .isEqualTo(List.of("0x40", "0x7f"));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Encode a series of integers, producing a series of bytes. -> two multi-byte values")
    public void encodeASeriesOfIntegersProducingASeriesOfBytesTwoMultiByteValues() {

        assertThat(variableLengthQuantity.encode(List.of(0x4000L, 0x123456L)))
                .isEqualTo(List.of(
                "0x81",
                "0x80",
                "0x0",
                "0xc8",
                "0xe8",
                "0x56"
        ));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Encode a series of integers, producing a series of bytes. -> many multi-byte values")
    public void encodeASeriesOfIntegersProducingASeriesOfBytesManyMultiByteValues() {

        assertThat(variableLengthQuantity.encode(List.of(
                0x2000L,
                0x123456L,
                0xfffffffL,
                0x0L,
                0x3fffL,
                0x4000L
        )))
                .isEqualTo(List.of(
                "0xc0",
                "0x0",
                "0xc8",
                "0xe8",
                "0x56",
                "0xff",
                "0xff",
                "0xff",
                "0x7f",
                "0x0",
                "0xff",
                "0x7f",
                "0x81",
                "0x80",
                "0x0"
        ));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Decode a series of bytes, producing a series of integers. -> one byte")
    public void decodeASeriesOfBytesProducingASeriesOfIntegersOneByte() {

        assertThat(variableLengthQuantity.decode(List.of(0x7fL)))
                .isEqualTo(List.of("0x7f"));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Decode a series of bytes, producing a series of integers. -> two bytes")
    public void decodeASeriesOfBytesProducingASeriesOfIntegersTwoBytes() {

        assertThat(variableLengthQuantity.decode(List.of(0xc0L, 0x0L)))
                .isEqualTo(List.of("0x2000"));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Decode a series of bytes, producing a series of integers. -> three bytes")
    public void decodeASeriesOfBytesProducingASeriesOfIntegersThreeBytes() {

        assertThat(variableLengthQuantity.decode(List.of(0xffL, 0xffL, 0x7fL)))
                .isEqualTo(List.of("0x1fffff"));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Decode a series of bytes, producing a series of integers. -> four bytes")
    public void decodeASeriesOfBytesProducingASeriesOfIntegersFourBytes() {

        assertThat(variableLengthQuantity.decode(List.of(0x81L, 0x80L, 0x80L, 0x0L)))
                .isEqualTo(List.of("0x200000"));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Decode a series of bytes, producing a series of integers. -> maximum 32-bit integer")
    public void decodeASeriesOfBytesProducingASeriesOfIntegersMaximum32BitInteger() {

        assertThat(variableLengthQuantity.decode(List.of(
                0x8fL,
                0xffL,
                0xffL,
                0xffL,
                0x7fL
        )))
                .isEqualTo(List.of("0xffffffff"));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Decode a series of bytes, producing a series of integers. -> "
            + "incomplete sequence causes error")
    public void decodeASeriesOfBytesProducingASeriesOfIntegersIncompleteSequenceC() {

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> variableLengthQuantity.decode(List.of(0xffL)))
                .withMessage("Invalid variable-length quantity encoding");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Decode a series of bytes, producing a series of integers. -> "
            + "incomplete sequence causes error, even if value is zero")
    public void decodeASeriesOfBytesProducingASeriesOfIntegersIncompleteSequenceC2() {

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> variableLengthQuantity.decode(List.of(0x80L)))
                .withMessage("Invalid variable-length quantity encoding");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Decode a series of bytes, producing a series of integers. -> multiple values")
    public void decodeASeriesOfBytesProducingASeriesOfIntegersMultipleValues() {

        assertThat(variableLengthQuantity.decode(List.of(
                0xc0L,
                0x0L,
                0xc8L,
                0xe8L,
                0x56L,
                0xffL,
                0xffL,
                0xffL,
                0x7fL,
                0x0L,
                0xffL,
                0x7fL,
                0x81L,
                0x80L,
                0x0L
        )))
                .isEqualTo(List.of(
                "0x2000",
                "0x123456",
                "0xfffffff",
                "0x0",
                "0x3fff",
                "0x4000"
        ));

    }

}
