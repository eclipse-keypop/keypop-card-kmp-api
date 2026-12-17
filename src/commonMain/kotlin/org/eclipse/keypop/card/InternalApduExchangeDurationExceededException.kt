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

import kotlin.jvm.JvmOverloads

/**
 * [Normative definition -- Terminal Card API 3.0, Internal APDU Exchange Duration
 * Exceeded](https://docs.terminal-api.calypsonet.org/card/latest-3.0/#type_InternalApduExchangeDurationExceeded)
 *
 * @since 3.0.0
 */
public open class InternalApduExchangeDurationExceededException
@JvmOverloads
constructor(
    message: String,
    /** @since 3.0.0 */
    public val cardResponse: CardResponse?,
    /** @since 3.0.0 */
    public val isCardResponseComplete: Boolean,
    cause: Throwable? = null
) : RuntimeException(message, cause)
