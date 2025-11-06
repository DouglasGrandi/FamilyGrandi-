# Contribuindo

## Branches
- `main`: releases (protegida)
- `develop`: integração

## Fluxo
1. Crie branch a partir de `develop`: `feature/nome`
2. Abra PR para `develop` (CI precisa ficar verde)
3. Merge em `main` via PR e tag `vX.Y.Z` para gerar build

## Convenções
- Kotlin/Compose, JDK 17
- Gradle wrapper do repositório
- Commits: escopo curto, ex: `feat(queue): reordenação`
