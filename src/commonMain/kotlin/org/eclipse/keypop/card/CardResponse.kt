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

/**
 * [Normative definition -- Terminal Card API 3.0, Card
 * Response](https://docs.terminal-api.calypsonet.org/card/latest-3.0/#type_CardResponse)
 *
 * @since 3.0.0
 */
public data class CardResponse(
    /**
     * [Normative definition -- Terminal Card API 3.0, Card Response, row
     * `apduResponses`](https://docs.terminal-api.calypsonet.org/card/latest-3.0/#type_CardResponse)
     *
     * @since 3.0.0
     */
    val apduResponses: List<ApduResponse>
)
