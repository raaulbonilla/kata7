for version in v1 v2; do
  for call in 1 2 3 4 5 6; do
    curl -sS -fi "http://127.0.0.1:8080/api/$version/fibonacci/?n=10"
  done
done