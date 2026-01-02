1. Запустить Docker Desktop под администратором
2. Запустить IDE под администратором
3. mvn clean install -U <- собрать приложение
4. docker build --platform linux/amd64 -t mantogin/mantogin-auth-app:1.0.0 . <- сборка для заливки на dockerhub
5. docker image push mantogin/mantogin-auth-app:1.0.0 <- размещение образа на dockerhub
6. https://hub.docker.com/repository/docker/mantogin/mantogin-auth-app/general <- Проверить, что докер залился на докерхаб
7. # kubectl delete -f ./kuber/deployment.yaml <- Удалить развертывание образа
8. # minikube image rm mantogin/mantogin-auth-app:1.0.0 <- Выполнить команду если в выводе предыдущей комадны в списке образов был образ mantogin/mantogin-auth-app:1.0.0
9. kubectl apply -f ./kuber/deployment.yaml
10. kubectl --namespace default port-forward pod/mantogin-auth-app-54db86865d-gdg59 8000 <- Проброс порта до Пода 
11. kubectl apply -f .\kuber\ -n default
12. В отдельном окне запустить
   1. minikube tunnel 
13. kubectl logs -f nginx-ingress-ingress-nginx-controller-789775fc8d-nkb28 -n ingress-nginx
14. newman run mantogin-auth-app-postman-collection.json