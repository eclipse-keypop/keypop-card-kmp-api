/* **************************************************************************************
 * Copyright (c) 2026 Calypso Networks Association https://calypsonet.org/
 *
 * See the NOTICE file(s) distributed with this work for additional information
 * regarding copyright ownership.
 *
 * This program and the accompanying materials are made available under the terms of the
 * MIT License which is available at https://opensource.org/licenses/MIT
 *
 * SPDX-License-Identifier: MIT
 ************************************************************************************** */
package org.eclipse.keypop.card.spi

import kotlin.jvm.JvmOverloads

/**
 * [Normative definition -- Terminal Card API 3.0, APDU
 * Request](https://docs.terminal-api.calypsonet.org/card/latest-3.0/#type_ApduRequest)
 *
 * @since 3.0.0
 */
public data class ApduRequest
@JvmOverloads
constructor(
    /**
     * [Normative definition -- Terminal Card API 3.0, APDU Request, row
     * `apdu`](https://docs.terminal-api.calypsonet.org/card/latest-3.0/#type_ApduRequest)
     *
     * @since 3.0.0
     */
    val apdu: ByteArray,
    /**
     * [Normative definition -- Terminal Card API 3.0, APDU Request, row
     * `successfulStatusWords`](https://docs.terminal-api.calypsonet.org/card/latest-3.0/#type_ApduRequest)
     *
     * @since 3.0.0
     */
    val successfulStatusWords: Set<Int> = setOf(0x9000),
    /**
     * [Normative definition -- Terminal Card API 3.0, APDU Request, row
     * `info`](https://docs.terminal-api.calypsonet.org/card/latest-3.0/#type_ApduRequest)
     *
     * @since 3.0.0
     */
    val info: String? = null,
    /**
     * [Normative definition -- Terminal Card API 3.0, APDU Request, row
     * `apduExchangeMaxDurationUs`](https://docs.terminal-api.calypsonet.org/card/latest-3.0/#type_ApduRequest)
     *
     * @since 3.0.0
     */
    val apduExchangeMaxDurationUs: Long? = null
) {

  /**
   * Declared explicitly because of the [ByteArray] property: the equality a data class generates
   * compares arrays by identity, so two instances carrying the same bytes would not be equal.
   * Compared here on the contents of the array.
   *
   * @since 3.0.0
   */
  override fun equals(other: Any?): Boolean {
    if (this === other) return true
    if (other !is ApduRequest) return false
    return apdu.contentEquals(other.apdu) &&
        successfulStatusWords == other.successfulStatusWords &&
        info == other.info &&
        apduExchangeMaxDurationUs == other.apduExchangeMaxDurationUs
  }

  /** @since 3.0.0 */
  override fun hashCode(): Int {
    var result = apdu.contentHashCode()
    result = 31 * result + successfulStatusWords.hashCode()
    result = 31 * result + (info?.hashCode() ?: 0)
    result = 31 * result + (apduExchangeMaxDurationUs?.hashCode() ?: 0)
    return result
  }

  /**
   * Declared explicitly for the same reason as [equals]: the generated one would print the identity
   * of the [ByteArray] rather than its contents. Rendered in uppercase hexadecimal, the form in
   * which an APDU is read.
   *
   * @since 3.0.0
   */
  override fun toString(): String =
      "ApduRequest(apdu=${apdu.toHexString(HexFormat.UpperCase)}, " +
          "successfulStatusWords=$successfulStatusWords, info=$info, " +
          "apduExchangeMaxDurationUs=$apduExchangeMaxDurationUs)"
}
