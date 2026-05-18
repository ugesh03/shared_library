def call(String name) {
    echo "Hello ${name}, Welcome to Shared Library!"
    sh 'date'
    sh 'pwd'
}
