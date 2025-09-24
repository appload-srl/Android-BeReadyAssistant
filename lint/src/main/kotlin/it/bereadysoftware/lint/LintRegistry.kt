package it.bereadysoftware.lint

import com.android.tools.lint.client.api.IssueRegistry
import com.android.tools.lint.client.api.Vendor
import com.android.tools.lint.detector.api.CURRENT_API
import com.android.tools.lint.detector.api.Issue
import it.bereadysoftware.lint.annotation.NamedAnnotationDetector
import it.bereadysoftware.lint.room.CoroutineDaoFunctionsIssue
import it.bereadysoftware.lint.serialization.MissingSerializableAnnotationIssue

class LintRegistry : IssueRegistry() {
    override val issues: List<Issue> = listOf(
        MissingSerializableAnnotationIssue.ISSUE,
        MissingSerializableAnnotationIssue.RECOMMENDATION,
        CoroutineDaoFunctionsIssue.ISSUE,
        NamedAnnotationDetector.ISSUE,
    )

    override val api: Int = CURRENT_API

    override val vendor: Vendor = Vendor(
        vendorName = "Home Assistant",
        feedbackUrl = "https://github.com/home-assistant/android/issues",
        contact = "https://github.com/home-assistant/android/",
    )
}
