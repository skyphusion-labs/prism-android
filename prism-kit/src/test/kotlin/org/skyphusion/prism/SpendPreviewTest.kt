package org.skyphusion.prism

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull

class SpendPreviewTest {
  private fun model(micro: Long, unit: String) =
    ControlPlaneModel(id = "m", unitPrice = ControlPlaneUnitPrice(microUsdPerUnit = micro, unit = unit))

  /** The old label was "$0.05/second per request". Fails if "per request" is added to seconds. */
  @Test
  fun videoSecondShowsTotalForPickedDuration() {
    val t = SpendPreview.text(model(50_000, "second"), seconds = 15)
    assertEquals("Est. cost: $0.75 (15 s at $0.05/second; metered after success)", t)
    assertFalse(t!!.contains("per request"))
  }

  @Test
  fun videoSecondWithoutDurationShowsRateNotPerRequest() {
    val t = SpendPreview.text(model(50_000, "second"))
    assertEquals("Est. cost: $0.05/second (metered after success)", t)
    assertFalse(t!!.contains("per request"))
  }

  @Test
  fun requestUnitKeepsPerRequest() {
    assertEquals(
      "Est. cost: $0.04 per request (metered after success)",
      SpendPreview.text(model(40_000, "request")),
    )
  }

  @Test
  fun otherUnitsNeverSayPerRequest() {
    for (u in listOf("audio minute", "k-characters")) {
      assertEquals("Est. cost: $0.0060/$u (metered after success)", SpendPreview.text(model(6_000, u)))
    }
  }

  @Test
  fun includedAndMissing() {
    assertEquals(SpendPreview.INCLUDED, SpendPreview.text(model(0, "request")))
    assertNull(SpendPreview.text(ControlPlaneModel(id = "x")))
    assertNull(SpendPreview.text(null))
  }

  @Test
  fun catalogDecodeThenPreview() {
    val m =
      prismJson.decodeFromString(
        ControlPlaneModel.serializer(),
        """{"id":"v","modality":"video","unit_price":{"micro_usd_per_unit":50000,"unit":"second"}}""",
      )
    assertEquals("Est. cost: $0.50 (10 s at $0.05/second; metered after success)", SpendPreview.text(m, 10))
  }
}
