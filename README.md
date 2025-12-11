📱 Cat API App – Kotlin Android

Aplicativo Android desenvolvido em Kotlin que consome a TheCatAPI para exibir imagens, informações e detalhes sobre raças de gatos. O app foi estruturado seguindo boas práticas modernas do ecossistema Android, incluindo:

Navigation Component

Fragments

Retrofit + Gson

ViewPager2

AppBar + DrawerLayout

BottomNavigationView

MVVM simplificado

O objetivo do aplicativo é fornecer uma experiência organizada e intuitiva para navegar entre listas, detalhes e abas com informações adicionais dos gatos.

🛠️ Tecnologias Utilizadas
Linguagem:

Kotlin

Framework Mobile:

Android SDK + Jetpack Libraries

Arquitetura geral:

MVVM simplificado

Single Activity + múltiplos Fragments

Navigation Component

📦 Bibliotecas e Módulos Usados (5+)

Abaixo estão as principais dependências usadas no app, com explicação simples e direta:

✅ Retrofit

Biblioteca para fazer requisições HTTP para a TheCatAPI.

✅ Gson Converter (Retrofit Converter Gson)

Responsável por converter automaticamente JSON em objetos Kotlin.

✅ Navigation Component

Controla navegação entre Fragments, incluindo:

DrawerLayout

BottomNavigation

Tabs

✅ ViewPager2

Permite deslizar entre duas abas no TabsFragment.

✅ Material Components

Usados para criar o visual moderno com:

MaterialToolbar

BottomNavigationView

Drawer NavigationView

(Opcional, caso tenha usado)

Glide → carregar imagens da API com cache

Coroutines → chamadas assíncronas com Retrofit

🐾 API Consumida — TheCatAPI

O app acessa a API pública:

https://api.thecatapi.com/

Informações obtidas no app:

Lista de raças

Nome

País de origem

Nível de energia

Temperamento

Descrição

Imagens dos gatos

Esses dados são exibidos na Home e detalhados na tela de informações.

🧭 Estrutura de Navegação

O aplicativo utiliza uma navegação baseada em uma única Activity (MainActivity) com múltiplos Fragments, organizados assim:

🗂️ 1. Drawer Navigation (Menu Lateral)

Localizada na MainActivity, através de:

<com.google.android.material.navigation.NavigationView
    android:id="@+id/drawer_nav_view"
    ...
/>


Abre um menu lateral com opções de navegação global do app.

🔽 2. Bottom Navigation

Também na MainActivity:

HomeFragment

ExploreFragment

FavoritesFragment

Configurações feitas com:

bottomNav.setupWithNavController(navController)

📑 3. Tabs (Duas Abas)

Presente no TabsFragment, usando ViewPager2 + TabLayout:

Aba 1: Informações do gato

Aba 2: Imagens
(informações trocadas conforme a raça escolhida no Home)

🪟 4. Modal / Tela de Detalhes

Ao clicar em um item da lista da Home, o usuário é levado ao:

DetailFragment

Dentro dele fica o botão para abrir o:

DialogInfoFragment (Modal)

O modal apresenta informações extendidas do gato, organizadas em layout vertical.

📁 Estrutura do Projeto (Simplificada)
app/
 └── java/com.otavio.catapiddm/
      ├── MainActivity.kt
      ├── CatApplication.kt
      ├── network/
      │     ├── RetrofitInstance.kt
      │     └── CatApiService.kt
      ├── ui/
      │     ├── home/
      │     ├── detail/
      │     ├── tabs/
      │     └── dialog/
      └── model/

🚀 Como Rodar o Projeto

Clone o repositório

git clone https://github.com/SEU-USUARIO/NOME-DO-REPO.git


Abra no Android Studio

Aguarde sincronização do Gradle

Rode em um emulador ou dispositivo físico
