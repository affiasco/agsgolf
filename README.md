# Background

This was originally completed for WGU's Software Engineering Capstone course for the degree of BSc in Software Engineering.

# Annapolis Golf Exchange

This application is a full-stack CRUD application that leverages Java Springboot and VueJS. This application was created for the mythical 'Annapolis Golf Supply' company and is meant to be an inventory management system.

## Features

1. JSESSION Web Security for managing sessions and authentication.
2. Downloading reports from a Database in a CSV format.
3. Keyword search functionality.
4. POST/PUT/DELETE requests for products.
5. Fully reactive VueJS Frontend.
6. Bootstrap CSS design system.

## Infrastructure

When completed this application used the following infrastructure:

1. AWS Lightsail for a MySQL Database
2. AWS Elastic Beanstalk for server and compute resources.
3. AWS Certificate Manager for security for HTTPS transmission.
4. AWS Route 53 for DNS services.
5. Vercel for front-end deployments.

# LOCAL DEVELOPMENT

## Recommended IDE Setup

[VSCode](https://code.visualstudio.com/) + [Volar](https://marketplace.visualstudio.com/items?itemName=Vue.volar) (and disable Vetur).

## Type Support for `.vue` Imports in TS

TypeScript cannot handle type information for `.vue` imports by default, so we replace the `tsc` CLI with `vue-tsc` for type checking. In editors, we need [Volar](https://marketplace.visualstudio.com/items?itemName=Vue.volar) to make the TypeScript language service aware of `.vue` types.

## Customize configuration

See [Vite Configuration Reference](https://vite.dev/config/).

## Project Setup

```sh
npm install
```

### Compile and Hot-Reload for Development

```sh
npm run dev
```

### Type-Check, Compile and Minify for Production

```sh
npm run build
```

### Lint with [ESLint](https://eslint.org/)

```sh
npm run lint
```
