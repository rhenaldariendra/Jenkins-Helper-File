def call() {
    // try {
    //     def msg = sh(
    //         script: 'git log -1 --pretty=%B || echo ""', 
    //         returnStdout: true
    //     ).trim().toLowerCase()
        
    //     // Skip on: [ci-skip], [skip ci], [no ci], or --skip-ci--
    //     return (msg =~ /(\[|\-\-)(ci\-skip|skip ci|no ci)(\]|\-\-)/) 
    // } catch (e) {
    //     echo "Warning: Failed to check commit message - ${e}"
    //     return false
    // }
    try {
        def msg = sh(script: 'git log -1 --pretty=%B', returnStdout: true)
        return (msg =~ /(?i)\[?(ci\-?skip|skip\-?ci|no\-?ci)\]?/) 
    } catch(e) {
        echo "⚠️ Couldn't check commit message: ${e}"
        return false
    }
}