# PR Review - SOAP-to-REST API adapter (by Amit Kumar)

## Reviewer: Ravi Iyer
---

**Overall:** Good foundation but critical bugs need fixing before merge.

### `SoapAdapter.java`

> **Bug #1:** XML namespace handling strips all namespaces breaking elements that share names across namespaces
> This is the higher priority fix. Check the logic carefully and compare against the design doc.

### `XmlResponseMapper.java`

> **Bug #2:** Error response mapping returns HTTP 200 with error body instead of appropriate 4xx/5xx status
> This is more subtle but will cause issues in production. Make sure to add a test case for this.

---

**Amit Kumar**
> Acknowledged. I have documented the issues for whoever picks this up.
