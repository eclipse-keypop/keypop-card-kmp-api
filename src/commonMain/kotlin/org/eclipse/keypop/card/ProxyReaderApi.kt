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

import org.eclipse.keypop.card.spi.CardRequest
import org.eclipse.keypop.card.spi.MultichannelSmartCardSpi
import org.eclipse.keypop.card.spi.SmartCardSpi

/**
 * [Normative definition -- Terminal Card API 3.0, Proxy Reader
 * API](https://docs.terminal-api.calypsonet.org/card/latest-3.0/#type_ProxyReaderApi)
 *
 * @since 3.0.0
 */
public interface ProxyReaderApi {
  /**
   * [Normative definition -- Terminal Card API 3.0, Transmit Card
   * Request](https://docs.terminal-api.calypsonet.org/card/latest-3.0/#op_ProxyReaderApi_transmitCardRequest)
   *
   * @throws InternalApduExchangeDurationExceededException
   * @throws InternalCardCommunicationException
   * @throws InternalReaderCommunicationException
   * @throws InternalUnexpectedStatusWordException
   * @since 3.0.0
   */
  @Throws(
      InternalApduExchangeDurationExceededException::class,
      InternalCardCommunicationException::class,
      InternalReaderCommunicationException::class,
      InternalUnexpectedStatusWordException::class)
  public fun transmitCardRequest(cardRequest: CardRequest, smartCard: SmartCardSpi): CardResponse

  /**
   * [Normative definition -- Terminal Card API 3.0, Transmit Card Request And Close
   * Channel](https://docs.terminal-api.calypsonet.org/card/latest-3.0/#op_ProxyReaderApi_transmitCardRequestAndCloseChannel)
   *
   * @throws InternalApduExchangeDurationExceededException
   * @throws InternalCardCommunicationException
   * @throws InternalReaderCommunicationException
   * @throws InternalUnexpectedStatusWordException
   * @since 3.0.0
   */
  @Throws(
      InternalApduExchangeDurationExceededException::class,
      InternalCardCommunicationException::class,
      InternalReaderCommunicationException::class,
      InternalUnexpectedStatusWordException::class)
  public fun transmitCardRequestAndCloseChannel(
      cardRequest: CardRequest,
      multichannelSmartCard: MultichannelSmartCardSpi
  ): CardResponse

  /**
   * [Normative definition -- Terminal Card API 3.0, Close
   * Channel](https://docs.terminal-api.calypsonet.org/card/latest-3.0/#op_ProxyReaderApi_closeChannel)
   *
   * @throws InternalCardCommunicationException
   * @throws InternalReaderCommunicationException
   * @since 3.0.0
   */
  @Throws(InternalCardCommunicationException::class, InternalReaderCommunicationException::class)
  public fun closeChannel(multichannelSmartCard: MultichannelSmartCardSpi)
}
