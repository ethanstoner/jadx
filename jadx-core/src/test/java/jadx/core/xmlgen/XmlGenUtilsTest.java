package jadx.core.xmlgen;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class XmlGenUtilsTest {

	@Test
	void testFloatToString() {
		assertThat(XmlGenUtils.floatToString(0f)).isEqualTo("0");
		assertThat(XmlGenUtils.floatToString(24f)).isEqualTo("24");
		assertThat(XmlGenUtils.floatToString(-0.5f)).isEqualTo("-0.5");
		assertThat(XmlGenUtils.floatToString(0.1f)).isEqualTo("0.1");
		assertThat(XmlGenUtils.floatToString(1234.5f)).isEqualTo("1234.5");
	}

	@Test
	void testFloatToStringKeepValue() {
		assertThat(XmlGenUtils.floatToString(0.33333f)).isEqualTo("0.33333");
		assertThat(XmlGenUtils.floatToString(0.00001f)).isEqualTo("0.00001");
		assertThat(XmlGenUtils.floatToString(1.0E10f)).isEqualTo("10000000000");
	}

	@Test
	void testDecodeDimension() {
		assertThat(XmlGenUtils.decodeComplex(0x0005DC01, false)).isEqualTo("1500dp");
		assertThat(XmlGenUtils.decodeComplex(0x02694011, false)).isEqualTo("1234.5dp");
	}

	@Test
	void testDecodeFraction() {
		assertThat(XmlGenUtils.decodeComplex(0x0640A320, true)).isEqualTo("1250.4974%");
	}
}
