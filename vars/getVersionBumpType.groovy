def call() {
    // def commits = sh(script: 'git log --pretty=format:"%s" origin/development..HEAD', returnStdout: true).toLowerCase()
    def commits = sh(script: '''
                                git log -1 --grep='\\[ci-skip\\]' --invert-grep --pretty=format:"%s" HEAD
                            ''', returnStdout: true).trim().toLowerCase()
    if (commits.contains('#major')) return "major"
    if (commits.contains('#minor')) return "minor"
    return "patch" // Default
}