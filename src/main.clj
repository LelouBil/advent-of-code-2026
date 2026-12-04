(ns main
  (:import
   (java.nio.file Paths)))

(defn day-folder [day] (let [filepath (Paths/get (:path day) (into-array String []))]
                         (->
                           (.getParent filepath))))


(defn run-day [day] (let [folder (day-folder day)
                          input (.resolve folder "input")
                          slurped-input (slurp (.toString input))
                          example (.resolve folder "example")
                          slurped-example (slurp (.toString example))
                          parsed-example ((:parse day) slurped-example)
                          parsed-input ((:parse day) slurped-input)]
                      [(println "-- example --")
                       (println "Parsed: ")
                       (println parsed-example)
                       (println "-- Step 1")
                       (println ((:step1 day) parsed-example))
                       (println "-- Step 2")
                       (println ((:step2 day) parsed-example))
                       (println "-- input --")
                       (println "-- Step 1")
                       (println ((:step1 day) parsed-input))
                       (println "-- Step 2")
                       (println ((:step2 day) parsed-input))]))
