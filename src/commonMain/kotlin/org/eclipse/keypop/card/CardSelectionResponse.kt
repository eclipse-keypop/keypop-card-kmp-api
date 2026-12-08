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
    /**
     * [Normative definition -- Terminal Card API 3.0, Card Selection Response, row
     * `channel`](https://docs.terminal-api.calypsonet.org/card/latest-3.0/#type_CardSelectionResponse)
     *
     * @since 3.0.0
     */
    val channel: Int,
    /**
     * [Normative definition -- Terminal Card API 3.0, Card Selection Response, row
     * `powerOnData`](https://docs.terminal-api.calypsonet.org/card/latest-3.0/#type_CardSelectionResponse)
     *
     * @since 3.0.0
     */
    val powerOnData: String?,
    /**
     * [Normative definition -- Terminal Card API 3.0, Card Selection Response, row
     * `selectApplicationResponse`](https://docs.terminal-api.calypsonet.org/card/latest-3.0/#type_CardSelectionResponse)
     *
     * @since 3.0.0
     */
    val selectApplicationResponse: ApduResponse?,
    /**
     * [Normative definition -- Terminal Card API 3.0, Card Selection Response, row
     * `hasMatched`](https://docs.terminal-api.calypsonet.org/card/latest-3.0/#type_CardSelectionResponse)
     *
     * @since 3.0.0
     */
    @get:JvmName("hasMatched") val hasMatched: Boolean,
    /**
     * [Normative definition -- Terminal Card API 3.0, Card Selection Response, row
     * `cardResponse`](https://docs.terminal-api.calypsonet.org/card/latest-3.0/#type_CardSelectionResponse)
     *
     * @since 3.0.0
     */
    val cardResponse: CardResponse?
)
