def call(env, ip, version) {
    sshagent(["phr-server-creds"]) {
        sh """
            ssh root@${ip} "
                cd /deployments
                docker pull ${DOCKER_REGISTRY}:${version}
                docker compose -f docker-compose.${env}.yml up -d
            "
        """
    }
}