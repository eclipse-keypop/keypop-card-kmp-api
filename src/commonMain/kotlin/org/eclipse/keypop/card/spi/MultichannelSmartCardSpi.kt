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

/**
 * [Normative definition -- Terminal Card API 3.0, Multichannel Smart Card
 * SPI](https://docs.terminal-api.calypsonet.org/card/latest-3.0/#type_MultichannelSmartCardSpi)
 *
 * @since 3.0.0
 */
public interface MultichannelSmartCardSpi : IsoSmartCardSpi {
  /**
   * [Normative definition -- Terminal Card API 3.0, Get
   * Channel](https://docs.terminal-api.calypsonet.org/card/latest-3.0/#op_MultichannelSmartCardSpi_getChannel)
   *
   * @since 3.0.0
   */
  public fun getChannel(): Int
}
