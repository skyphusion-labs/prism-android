package org.skyphusion.prism

/**
 * "Est. cost" line for unit-priced models (image, video, speech, STT, music).
 *
 * The unit comes from the plane (`unit_price.unit`). "per request" is said only for the
 * `request` unit. A `second` unit (video, prism-control-plane#150) shows the total for the
 * picked clip length when the screen knows it, else the per-second rate. Twin of iOS `SpendPreview`.
 */
object SpendPreview {
  const val INCLUDED = "Est. cost: included (no unit charge on this plan rate)"
  private const val SUFFIX = "metered after success"

  fun usd(microUsd: Long): String {
    val usd = microUsd / 1_000_000.0
    return if (usd >= 0.01) String.format("$%.2f", usd) else String.format("$%.4f", usd)
  }

  fun text(model: ControlPlaneModel?, seconds: Int? = null): String? {
    val label = model?.priceSnippet() ?: return null
    if (label == "included") return INCLUDED
    val up = model.unitPrice
    val micro = up?.microUsdPerUnit
    val unit = up?.unit
    if (micro == null || unit == null) {
      // Token-priced or unit-less entries: show the label, never "per request".
      return "Est. cost: $label ($SUFFIX)"
    }
    if (unit == "request") return "Est. cost: ${usd(micro)} per request ($SUFFIX)"
    if (unit == "second" && seconds != null && seconds > 0) {
      val total = Math.multiplyExact(micro, seconds.toLong())
      return "Est. cost: ${usd(total)} ($seconds s at ${usd(micro)}/second; $SUFFIX)"
    }
    return "Est. cost: ${usd(micro)}/$unit ($SUFFIX)"
  }
}
