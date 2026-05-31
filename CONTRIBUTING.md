# Contributing

## Development workflow

1. Create a feature branch from `main`.
2. Keep changes focused and small.
3. Run backend tests before opening a pull request.
4. Run frontend build before opening a pull request.
5. Update documentation when API behavior changes.

## Branch naming

```text
feature/<short-description>
bugfix/<short-description>
docs/<short-description>
```

## Commit style

Use concise commit messages:

```text
feat: add claim risk evaluation endpoint
fix: handle missing claim decision notes
docs: update local setup instructions
```

## Pull request checklist

- [ ] Backend tests pass
- [ ] Frontend build passes
- [ ] API changes are documented
- [ ] No secrets or generated build folders committed
