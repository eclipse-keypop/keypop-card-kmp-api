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
import kotlin.test.assertNotEquals
import kotlin.test.assertTrue

/**
 * The equality is declared by hand because of the [ByteArray] property; these cases are exactly
 * what the generated one would get wrong.
 */
internal class ApduRequestEqualityTest {

  @Test
  fun comparesTheContentOfTheApdu() {
    val one = ApduRequest(byteArrayOf(0, -92, 4, 0))
    val another = ApduRequest(byteArrayOf(0, -92, 4, 0))
    assertEquals(one, another)
    assertEquals(one.hashCode(), another.hashCode())
  }

  @Test
  fun separatesDifferentApdus() {
    assertNotEquals(ApduRequest(byteArrayOf(0, -92, 4, 0)), ApduRequest(byteArrayOf(0, -92, 4, 2)))
  }

  @Test
  fun printsTheApduInHexadecimal() {
    val rendered = ApduRequest(byteArrayOf(0, -92, 4, 0)).toString()
    assertTrue(rendered.contains("apdu=00A40400"), rendered)
  }
}
