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

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

/**
 * The default values are normative: the specification states them in the Default column of the
 * type, and a caller that omits them relies on them.
 */
internal class ApduRequestTest {

  @Test
  fun appliesTheDefaultsOfTheSpecification() {
    val request = ApduRequest(apdu = byteArrayOf(0, -92, 4, 0))
    assertEquals(setOf(0x9000), request.successfulStatusWords)
    assertNull(request.info)
    assertNull(request.apduExchangeMaxDurationUs)
  }
}
