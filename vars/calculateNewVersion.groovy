def call(type, major, minor, patch) {
    switch(type) {
        case "major": return "${major.toInteger() + 1}.0.0"
        case "minor": return "${major}.${minor.toInteger() + 1}.0"
        default:      return "${major}.${minor}.${patch.toInteger() + 1}"
    }
}