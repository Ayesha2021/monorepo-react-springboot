FROM node:22-alpine as build
WORKDIR /app
COPY package*.json ./
RUN npm ci
COPY . .
RUN npm run build

FROM nginx:alpine
#for CVE-2026-124747 ,also docker build --pull -t react-current-weather:v1 . (the --pull flag ensures Docker fetches the newest nginx:alpine image first).
RUN apk update && apk upgrade --no-cache
COPY --from=build /app/dist /usr/share/nginx/html
EXPOSE 80
CMD ["nginx", "-g", "daemon off;"]  