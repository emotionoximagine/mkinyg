// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
/*******************************************************************************
 * Copyright (c) 2017 Skymatic UG (haftungsbeschränkt).
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the accompanying LICENSE file.
 *******************************************************************************/
package org.cryptomator.common;

@FunctionalInterface
public interface SupplierThrowingException<T, E extends Throwable> {

	T get() throws E;

}
