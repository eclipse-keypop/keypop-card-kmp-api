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

import org.eclipse.keypop.card.CardSelectionResponse
import org.eclipse.keypop.card.InternalUnparsableSelectionResponseException

/**
 * [Normative definition -- Terminal Card API 3.0, Basic Card Selection Extension
 * SPI](https://docs.terminal-api.calypsonet.org/card/latest-3.0/#type_BasicCardSelectionExtensionSpi)
 *
 * @since 3.0.0
 */
public interface BasicCardSelectionExtensionSpi : CardSelectionExtensionSpi {
  /**
   * [Normative definition -- Terminal Card API 3.0,
   * Parse](https://docs.terminal-api.calypsonet.org/card/latest-3.0/#op_BasicCardSelectionExtensionSpi_parse)
   *
   * @throws InternalUnparsableSelectionResponseException
   * @since 3.0.0
   */
  @Throws(InternalUnparsableSelectionResponseException::class)
  public fun parse(cardSelectionResponse: CardSelectionResponse): SmartCardSpi
}
