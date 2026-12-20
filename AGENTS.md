# Topic lesson conventions

## Project purpose

This repository is a practical study aid for the Spring Certified Professional exam. Keep `main` as the bare-bone fruit-shop app and build each syllabus objective as a focused lesson.

## Branch pattern

- Use the official syllabus objective number and wording to name each topic.
- Create the starter branch as `<objective>-<lowercase-hyphenated-topic>-start`.
- Create the finished branch as `<objective>-<lowercase-hyphenated-topic>`, based on its matching starter branch.
- Start each new topic's starter branch from the latest `main`, not from a previous topic's solution, so lessons stay independent.

## Teaching approach

- Use a small, realistic fruit-shop scenario to make the objective practical.
- Include enough theory to explain the concept, but keep the emphasis on hands-on work.
- Keep setup code focused on enabling the lesson; clearly distinguish it from the concept being taught.
- Avoid unrelated features, dependencies, and changes to the base project.

## Starter branch

- Write a concise root `README.md` with the exact objective, scenario, brief theory, actionable steps, and verification command.
- Provide focused starter code and tests that guide the learner toward the objective.
- If a test is intentionally expected to fail, explain why in the README and ensure the failure is caused by the unfinished lesson task.

## Finished branch

- Complete the starter exercise and keep the tests passing.
- Update the README to explain the relevant implementation and how to verify it.
- Include a `quiz.md` with questions about the objective. Put each answer in a collapsible block directly after its question.
- Vary the correct answer positions in multiple-choice questions; avoid predictable answer patterns.
- Document how to view test results in a browser when useful. On Linux, this project generates the report at `target/reports/surefire.html` with:

  ```bash
  ./mvnw test surefire-report:report && xdg-open target/reports/surefire.html
  ```

## Style and verification

- Preserve the Java and Spring versions configured on `main`; use the Maven Wrapper and the project's JDK 17 target.
- Use relevant, restrained emojis in Markdown and, where helpful, JUnit `@DisplayName` values. Keep Java identifiers and application behavior conventional.
- Run `./mvnw test` on the finished branch. On a starter branch, verify that it compiles and that any expected test failure is the one described in the README.
