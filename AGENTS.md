# Agent Guidelines for code8

This file provides guidance for agentic coding agents operating in this repository.

## Build, Lint, and Test Commands

### JavaScript/TypeScript Projects
```bash
# Install dependencies
npm install

# Run development server
npm run dev

# Build for production
npm run build

# Run linter
npm run lint

# Run type checker
npm run typecheck

# Run tests
npm test

# Run a single test file
npm test -- path/to/testfile.test.ts
npm test -- --testNamePattern="test name"

# Run tests in watch mode
npm test -- --watch
```

### Python Projects
```bash
# Install dependencies
pip install -r requirements-dev.txt

# Run linter (ruff)
ruff check .

# Run formatter (ruff)
ruff format .

# Run type checker (mypy)
mypy .

# Run tests (pytest)
pytest

# Run a single test
pytest path/to/test_file.py::test_function_name

# Run tests in watch mode
pytest --watch
```

### Go Projects
```bash
# Build
go build ./...

# Run linter (golangci-lint)
golangci-lint run

# Run tests
go test ./...

# Run a single test
go test -run TestName ./...
```

## Code Style Guidelines

### General Principles
- Keep functions small and focused (single responsibility)
- Write self-documenting code; add comments only for complex logic
- Use meaningful variable and function names
- Avoid premature abstraction

### Imports
- Group imports: standard library, third-party, local modules
- Use absolute imports over relative imports when possible
- Sort imports alphabetically within groups

### Formatting
- Follow project-established indentation (spaces vs tabs)
- Keep lines under 100-120 characters
- Use consistent line endings (LF)
- Add trailing commas where appropriate

### Types
- Use explicit types for function parameters and return values
- Prefer interfaces over type aliases for object shapes
- Use generics for reusable components
- Avoid `any`; use `unknown` when type is truly unknown

### Naming Conventions
- **Files**: kebab-case (Python), PascalCase (React components), camelCase (JS/TS)
- **Functions/variables**: camelCase
- **Classes/Types/Interfaces**: PascalCase
- **Constants**: SCREAMING_SNAKE_CASE
- **Boolean variables**: prefix with `is`, `has`, `should`, `can`

### Error Handling
- Use typed errors (custom error classes)
- Never swallow errors silently
- Propagate errors with context
- Handle errors at appropriate levels

### React/Frontend Specific
- Use functional components with hooks
- Colocate related files (component + tests + styles)
- Extract reusable logic into custom hooks
- Use TypeScript for all components

### Testing
- Test behavior, not implementation
- Use descriptive test names: `should_return_empty_array_when_no_items`
- Follow AAA pattern: Arrange, Act, Assert
- Mock external dependencies
- Test edge cases and error paths

### Git Conventions
- Write concise, descriptive commit messages
- Use feature branches for new work
- Squash commits before merging
- Include issue/ticket numbers in branch names

## Project-Specific Notes

*(This section will be populated as the project grows)*

### Technology Stack
- [To be determined based on project requirements]

### Key Directories
- `src/` - Source code
- `tests/` - Test files
- `docs/` - Documentation
- `scripts/` - Build/utility scripts

### Environment Variables
- Never commit secrets or credentials
- Use `.env.example` for required environment variables
- Document all required variables

### Code Review Checklist
- [ ] Tests pass
- [ ] No linting errors
- [ ] Types are correct
- [ ] No hardcoded secrets
- [ ] Documentation updated if needed
- [ ] Edge cases handled
