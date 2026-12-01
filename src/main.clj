(ns main
  (:import
   (java.nio.file Paths)))

(defn day-folder [day] (let [filepath (Paths/get (:script_path day) (into-array String []))]
                         (->
                           (.getParent filepath))))

(defrecord Day [script_path parse step_01 step_02])

(defn run_day [day] (let [folder (day-folder day)
                          input (.resolve folder "input")
                          slurped_input (slurp (.toString input))
                          example (.resolve folder "example")
                          slurped_example (slurp (.toString example))
                          parsed-example ((:parse day) slurped_example)
                          parsed-input ((:parse day) slurped_input)]
                      [(println "-- example --")
                       (println "Parsed: ")
                       (println parsed-example)
                       (println "-- Step 1")
                       (println ((:step_01 day) parsed-example))
                       (println "-- Step 2")
                       (println ((:step_02 day) parsed-example))
                       (println "-- input --")
                       (println "-- Step 1")
                       (println ((:step_01 day) parsed-input))
                       (println "-- Step 2")
                       (println ((:step_02 day) parsed-input))]))
