# FINSERV-4110: Refactor SOAP-to-REST API adapter

**Status:** In Progress · **Priority:** Medium
**Sprint:** Sprint 24 · **Story Points:** 5
**Reporter:** Sunil Patil (Integration Lead) · **Assignee:** You (Intern)
**Due:** End of sprint (Friday)
**Labels:** `backend`, `java`, `integration`, `refactor`
**Task Type:** Code Maintenance

---

## Description

The SOAP-to-REST adapter **works correctly** — it converts SOAP XML responses into JSON REST format. However, the code is hard to maintain: XML parsing uses string manipulation instead of a proper parser, error handling swallows exceptions, and the mapping is hardcoded.

Refactor without breaking existing tests.

## What Needs Improvement

Look for `// TODO (code review):` comments:
- XML response mapping uses hardcoded field names
- Error handling catches all exceptions silently
- No input validation on incoming SOAP responses
- String-based XML parsing instead of DOM/SAX parser
- No logging for debugging failed conversions

## Acceptance Criteria

- [ ] All `// TODO (code review):` items addressed
- [ ] XML parsing uses proper library or DOM methods
- [ ] Error handling preserves and propagates error context
- [ ] Field mapping is configurable, not hardcoded
- [ ] All existing tests still pass
