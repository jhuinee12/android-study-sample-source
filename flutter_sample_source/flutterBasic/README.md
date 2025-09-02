# flutter_basic_first_project

A new Flutter project.

## Getting Started

This project is a starting point for a Flutter application.

A few resources to get you started if this is your first Flutter project:

- [Lab: Write your first Flutter app](https://docs.flutter.dev/get-started/codelab)
- [Cookbook: Useful Flutter samples](https://docs.flutter.dev/cookbook)

For help getting started with Flutter development, view the
[online documentation](https://docs.flutter.dev/), which offers tutorials,
samples, guidance on mobile development, and a full API reference.

```text
lib/
├── core/
│   ├── error/           # 에러 처리
│   ├── network/         # 네트워크 체크
│   └── usecases/        # UseCase 추상 클래스
├── features/
│   └── user/
│       ├── data/
│       │   ├── datasources/    # API, DB 호출
│       │   ├── models/         # DTO (Data Transfer Object)
│       │   └── repositories/   # Repository 구현
│       ├── domain/
│       │   ├── entities/       # 순수한 비즈니스 객체
│       │   ├── repositories/   # Repository 인터페이스
│       │   └── usecases/       # 비즈니스 로직
│       └── presentation/
│           ├── bloc/           # 상태 관리
│           ├── pages/          # 화면
│           └── widgets/        # UI 컴포넌트
└── injection_container.dart    # 의존성 주입 설정
```