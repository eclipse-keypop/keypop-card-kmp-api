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
 * [Normative definition -- Terminal Card API 3.0, Card Selection
 * Request](https://docs.terminal-api.calypsonet.org/card/latest-3.0/#type_CardSelectionRequest)
 *
 * @since 3.0.0
 */
public data class CardSelectionRequest
@JvmOverloads
constructor(
    /**
     * [Normative definition -- Terminal Card API 3.0, Card Selection Request, row
     * `successfulSelectionStatusWords`](https://docs.terminal-api.calypsonet.org/card/latest-3.0/#type_CardSelectionRequest)
     *
     * @since 3.0.0
     */
    val successfulSelectionStatusWords: Set<Int> = setOf(0x9000),
    /**
     * [Normative definition -- Terminal Card API 3.0, Card Selection Request, row
     * `cardRequest`](https://docs.terminal-api.calypsonet.org/card/latest-3.0/#type_CardSelectionRequest)
     *
     * @since 3.0.0
     */
    val cardRequest: CardRequest? = null
)
