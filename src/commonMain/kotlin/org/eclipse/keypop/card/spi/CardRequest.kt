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

import kotlin.jvm.JvmName

/**
 * [Normative definition -- Terminal Card API 3.0, Card
 * Request](https://docs.terminal-api.calypsonet.org/card/latest-3.0/#type_CardRequest)
 *
 * @since 3.0.0
 */
public data class CardRequest(
    /**
     * [Normative definition -- Terminal Card API 3.0, Card Request, row
     * `apduRequests`](https://docs.terminal-api.calypsonet.org/card/latest-3.0/#type_CardRequest)
     *
     * @since 3.0.0
     */
    val apduRequests: List<ApduRequest>,
    /**
     * [Normative definition -- Terminal Card API 3.0, Card Request, row
     * `shouldStopOnUnsuccessfulStatusWord`](https://docs.terminal-api.calypsonet.org/card/latest-3.0/#type_CardRequest)
     *
     * @since 3.0.0
     */
    @get:JvmName("shouldStopOnUnsuccessfulStatusWord")
    val shouldStopOnUnsuccessfulStatusWord: Boolean
)
