package com.qa.openkart.constants;

import java.util.List;

public class AppConstants {

	public static final String LOGIN_PAGE_TITLE = "Account Login";
	public static final String ACCOUNT_PAGE_TITLE = "My Account";
	public static final String RESULTS_PAGE_TITLE = "Search - Macbook";
	public static final String PRODUCTINFO_PAGE_TITLE = "MacBook Pro";
	public static final String LOGIN_PAGE_FRACTION_URL = "route=account/login";
	public static final int DEFAULT_SHORT_TIME_OUT = 5;
	public static final int DEFAULT_MEDIUM_TIME_OUT = 10;
	public static final int DEFAULT_LONG_TIME_OUT = 13;
	public static final String ACC_PAGE_FRACTION_URL = "route=account/account";
	public static final List<String> EXPECTED_HEADER_LIST = List.of("My Account", "My Orders", "My Affiliate Account",
			"Newsletter");
	public static final String USER_REGISTER_SUCCESS_MESSAGE = "Your Account Has Been Created!";
}
