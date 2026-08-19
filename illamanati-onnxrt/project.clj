(defproject org.uncomplicate/illamanati-onnxrt "0.10.0"
  :license {:name "Eclipse Public License"
            :url "http://www.eclipse.org/legal/epl-v10.html"}
  :dependencies [[org.clojure/clojure "1.12.5"]
                 [org.uncomplicate/neanderthal-base "0.66.1"]
                 [org.uncomplicate/deep-diamond-base "0.47.1"]
                 [org.uncomplicate/deep-diamond-dnnl "0.47.1"]
                 [org.uncomplicate/diamond-onnxrt "0.30.0"]
                 [org.uncomplicate/snapdragan-base "0.9.0"]
                 [org.uncomplicate/illamanati-base "0.10.0"]]

  ;; Most of the following dependencies can be left out if you already have compatible binaries
  ;; installed globally through your operating system's package manager.
  :profiles {:dev [:dev/all ~(leiningen.core.utils/get-os)]
             :dev/all {:plugins [[lein-midje "3.2.1"]]
                       :dependencies [[midje "1.10.10"]]
                       :resource-paths ["../data"]
                       :global-vars {*warn-on-reflection* true
                                     *assert* false
                                     *unchecked-math* :warn-on-boxed
                                     *print-length* 128}
                       :jvm-opts ^:replace ["-Dclojure.compiler.direct-linking=tru"
                                            "--enable-native-access=ALL-UNNAMED"]}
             :linux {:dependencies [[org.uncomplicate/illamanati-cuda "0.10.0"]
                                    [org.uncomplicate/snapdragan-cuda "0.9.0"]
                                    [org.bytedeco/onnxruntime-platform-gpu "1.28.0-1.5.14"]
                                    [org.uncomplicate/neanderthal-mkl "0.66.1"]
                                    [org.bytedeco/mkl "2026.1-1.5.14" :classifier "linux-x86_64-redist"]
                                    [org.bytedeco/cuda-redist "13.3-9.25-1.5.14" :classifier "linux-x86_64"]
                                    [org.bytedeco/cuda-redist-cublas "13.3-9.25-1.5.14" :classifier "linux-x86_64"]
                                    [org.bytedeco/cuda-redist-cudnn "13.3-9.25-1.5.14" :classifier "linux-x86_64"]
                                    [org.bytedeco/cuda-redist-nccl "13.3-9.25-1.5.14" :classifier "linux-x86_64"]]}
             :windows {:dependencies [[org.uncomplicate/illamanati-cuda "0.10.0"]
                                      [org.uncomplicate/snapdragan-cuda "0.9.0"]
                                      [org.bytedeco/onnxruntime-platform-gpu "1.28.0-1.5.14"]
                                      [org.uncomplicate/neanderthal-mkl "0.66.1"]
                                      [org.bytedeco/mkl "2026.1-1.5.14" :classifier "windows-x86_64-redist"]
                                      [org.bytedeco/cuda-redist "13.3-9.25-1.5.14" :classifier "windows-x86_64"]
                                      [org.bytedeco/cuda-redist-cublas "13.3-9.25-1.5.14" :classifier "windows-x86_64"]
                                      [org.bytedeco/cuda-redist-cudnn "13.3-9.25-1.5.14" :classifier "windows-x86_64"]
                                      [org.bytedeco/cuda-redist-nccl "13.3-9.25-1.5.14" :classifier "windows-x86_64"]]}
             :macosx {:dependencies [[org.uncomplicate/neanderthal-accelerate "0.66.1"]
                                     [org.bytedeco/openblas "0.3.34-1.5.14" :classifier "macosx-arm64"]]}}

  ;; Wee need this for the DNNL binaries, for the latest version is not available in the Maven Central yet
  :repositories [["maven-central-snapshots" "https://central.sonatype.com/repository/maven-snapshots"]]

  ;; We need direct linking for properly resolving types in heavy macros and avoiding reflection warnings!
  :jvm-opts ^:replace ["-Dclojure.compiler.direct-linking=true"
                       "--enable-native-access=ALL-UNNAMED"]

  :javac-options ["--release" "21" "-Xlint:-options"]

  ;; :global-vars {*warn-on-reflection* true
  ;;               *assert* false
  ;;               *unchecked-math* :warn-on-boxed
  ;;               *print-length* 16}
  )
