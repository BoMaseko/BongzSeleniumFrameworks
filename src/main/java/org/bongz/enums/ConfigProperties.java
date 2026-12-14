package org.bongz.enums;


/**
 * Enums to restrict the values used on Property files. Without using enums there can be null pointer exceptions happening
 * because of typos.
 * <p>
 * Whenever a new value is added to property file, corresponding enum should be created here.<p>
 * 
 *Mar 7, 2022
 * @author Bongani Maseko
 *@version 1.0
 *@since 1.0
 *@see org.bongz.utils.PropertyUtils
 */
public enum ConfigProperties {
	ENVIRONMENT,

	OVERRIDEREPORTS,

	PASSEDSTEPSCREENSHOT,

	FAILEDSTEPSCREENSHOT,

	SKIPPEDSTEPSCREENSHOT,

	RETRYFAILEDTESTS,

	RUNMODE,

	HEADLESS,

	SENDRESULTSTOELK,

	SENDEMAILREPORT,

	SELENIUMGRIDURL,

	ELASTICURL
}
