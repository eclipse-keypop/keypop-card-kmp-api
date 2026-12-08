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

import kotlin.jvm.JvmName

/**
 * [Normative definition -- Terminal Card API 3.0, Card Selection
 * Response](https://docs.terminal-api.calypsonet.org/card/latest-3.0/#type_CardSelectionResponse)
 *
 * @since 3.0.0
 */
public data class CardSelectionResponse(
    /** @since 3.0.0 */
    val channel: Int,
    /** @since 3.0.0 */
    val powerOnData: String?,
    /** @since 3.0.0 */
    val selectApplicationResponse: ApduResponse?,
    /** @since 3.0.0 */
    @get:JvmName("hasMatched") val hasMatched: Boolean,
    /** @since 3.0.0 */
    val cardResponse: CardResponse?
)
