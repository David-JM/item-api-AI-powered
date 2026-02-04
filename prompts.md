
# AI Tools

The construction of this API was done using Gemini CLI alternating between its 2.5 Pro and 2.5 Fast models, reviewing each of the suggestions and changes made by the tool, implementing manual adjustments where necessary, for example, with the structuring of the multi-module project with Gradle and the configuration of custom execution tasks.

## Prompts

Some of the prompts used:

- Hi Gemini, i need build a backend API that provides all necessary data to support an item detail page and related information, it must be done efficiently and using best development practices,

- Please, change the suggested tech stack to Java with Spring boot and Webflux, but I would like to keep the interactive documentation, and also do the project structuring following the principles of Clean Architecture to ensure it's maintainable, testable, and adheres to best development practices.

- Use Java versión 23 and gradle

- keep the InMemoryItemRepository class, but add another driven adapter using mongo db in memory like embed or similar

- to the suggested plan add a global handler error or utility in combination with the functional routing model and the necessary custom exception clases

-  please refactor the versions of embed mongo and open api dependencies into configuration variables inside .gradle file

---
- Hi gemini, i made some changes to the project item-api, please analyze the entire project again

- ok, now i need add some test to the project, first add unit test with the profile test and to use the mongo repository with flapdodle embed configuration, second i want to add some acceptance tests using karate or any better tool that you can suggest to me

- Now, I want to improve the entire app, for example refactor the dependency injection using lombok anotations in all clases

- now replaces any system.out.print with a safe and fast log utility

- great, now refactor any magic number or hardcoded string into constants

- please refactor ItemServiceTest and MongoconfigTest i want to use the latest version of junit and use a mock library like mockito or any better instead of using autowired for real unis testing without real instances of dependencies