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
package org.eclipse.keypop.card

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotEquals
import kotlin.test.assertTrue

/**
 * The equality is declared by hand because of the [ByteArray] property; these cases are exactly
 * what the generated one would get wrong.
 */
internal class ApduResponseEqualityTest {

  @Test
  fun comparesTheContentOfTheApdu() {
    val one = ApduResponse(byteArrayOf(-112, 0), null)
    val another = ApduResponse(byteArrayOf(-112, 0), null)
    assertEquals(one, another)
    assertEquals(one.hashCode(), another.hashCode())
  }

  @Test
  fun separatesDifferentApdus() {
    assertNotEquals(
        ApduResponse(byteArrayOf(-112, 0), null),
        ApduResponse(byteArrayOf(0x6A, 0x82.toByte()), null))
  }

  @Test
  fun printsTheApduInHexadecimal() {
    val rendered = ApduResponse(byteArrayOf(-112, 0), null).toString()
    assertTrue(rendered.contains("apdu=9000"), rendered)
  }
}
