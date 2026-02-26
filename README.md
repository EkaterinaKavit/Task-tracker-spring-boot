Task Tracker API (Spring Boot)

Учебный проект по созданию REST API для управления задачами/заметками. 
Разработан в рамках изучения Spring Boot и построения трёхуровневой архитектуры.

##Технологии

- Java 17
- Spring Boot 3.x
- Maven
- REST API
- In-memory хранилище (ConcurrentHashMap)
- HTTP Client(для тестирования запросов)

##Структура проекта

src/
├── main/
│   ├── java/com/example/TaskTracker_springboot/
│   │   ├── Controller/      # REST-контроллеры TaskController
│   │   ├── model/           # Task
│   │   ├── TaskTrackerApplication  #главный файл          
│   └── resources/
│       └── application.properties
├── requests.http            # Тестовые HTTP-запросы
└── pom.xml

##Запуск проекта

1. **Клонировать репозиторий**
   ```bash
   git clone https://github.com/твой-логин/task-tracker-spring-boot.git
   cd task-tracker-spring-boot
   ```

2. **Собрать и запустить**
   ```bash
   ./mvnw spring-boot:run
   ```
   Или через IDE: запустить метод `main` в классе `TaskTrackerApplication`.

3. **Приложение запустится на** `http://localhost:8080`

##Доступные эндпоинты

POST  api/tasks  - Создать новую заметку
GET api/tasks - Получить все заметки
GET api/tasks/{id} - Получить заметку по ID
PUT api/tasks/{id} - Обновить заметку
DELETE api/tasks/{id} - Удалить заметку по ID
GET api/tasks/search?phrase=... - Поиск заметки по заголовку


###Примеры запросов

**Создание заметки
'''http
POST /api/tasks
Content-Type: application/json

{
  "title": "Изучить Spring Boot",
  "content": "Прочитать документацию, написать тестовый проект"
}

