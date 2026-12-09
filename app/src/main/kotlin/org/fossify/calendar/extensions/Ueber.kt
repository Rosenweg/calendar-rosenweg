package org.fossify.calendar.extensions

import org.fossify.calendar.R
import org.fossify.commons.activities.BaseSimpleActivity
import org.fossify.commons.helpers.LICENSE_JODA
import org.fossify.commons.models.FAQItem

/**
 * Ueber-Seite der App (Lizenzen und FAQ wie bisher). Aufgerufen aus dem Menue der Hauptansicht und
 * aus dem Rosenweg-Abschnitt der Einstellungen (RosenwegEinstellungen.einbinden).
 */
fun BaseSimpleActivity.launchAbout() {
    val licenses = LICENSE_JODA

    val faqItems = arrayListOf(
        FAQItem(
            title = "${getString(R.string.faq_2_title)} ${getString(R.string.faq_2_title_extra)}",
            text = R.string.faq_2_text
        ),
        FAQItem(R.string.faq_5_title, R.string.faq_5_text),
        FAQItem(R.string.faq_3_title, R.string.faq_3_text),
        FAQItem(R.string.faq_6_title, R.string.faq_6_text),
        FAQItem(R.string.faq_1_title, R.string.faq_1_text),
        FAQItem(
            title = org.fossify.commons.R.string.faq_1_title_commons,
            text = org.fossify.commons.R.string.faq_1_text_commons
        ),
        FAQItem(
            title = org.fossify.commons.R.string.faq_4_title_commons,
            text = org.fossify.commons.R.string.faq_4_text_commons
        ),
        FAQItem(R.string.faq_4_title, R.string.faq_4_text)
    )

    if (resources.getBoolean(org.fossify.commons.R.bool.is_google_play_build)) {
        faqItems.add(
            FAQItem(
                title = org.fossify.commons.R.string.faq_2_title_commons,
                text = org.fossify.commons.R.string.faq_2_text_commons
            )
        )
        faqItems.add(
            FAQItem(
                title = org.fossify.commons.R.string.faq_6_title_commons,
                text = org.fossify.commons.R.string.faq_6_text_commons
            )
        )
        faqItems.add(
            FAQItem(
                title = org.fossify.commons.R.string.faq_7_title_commons,
                text = org.fossify.commons.R.string.faq_7_text_commons
            )
        )
    }

    startAboutActivity(
        appNameId = R.string.app_name,
        licenseMask = licenses,
        versionName = org.fossify.calendar.BuildConfig.VERSION_NAME,
        faqItems = faqItems,
        showFAQBeforeMail = true
    )
}
