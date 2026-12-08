// famfs_rel_regression_public_arm64.groovy
//
// famfs_rel_regression_public on an arm64 guest: build + boot ONE public kernel
// cross-compiled for arm64 under run_qemu (qemu-system-aarch64 'virt' machine,
// TCG on the x86 agent, nfit_test devdax), then build ('make release') +
// smoke-test (run_smoke.sh --fuse --release) + unit-test (ctest in release/) each famfs
// ref in FAMFS_REFS in that single boot.
//
// Thin entrypoint: the whole job, including its parameters, is
// groovy/famfs_regression.groovy; this file only picks the build type and the
// architecture. Siblings: famfs_dbg_regression_public_arm64 (debug build),
// famfs_{dbg,rel}_regression_public (the x86_64/KVM originals). Dispatched by
// scripts/famfs-regression-watch.sh once listed in its JOBS (no Jenkins
// trigger of its own). See docs/famfs_regression_public.md, "arm64 variants".

node('run_qemu') {                                 // build/run_qemu agent on thing1
    git url: 'git@github.com:jagalactic/famfs_jenkins.git'
    def worker = load 'groovy/famfs_regression.groovy'
    worker.call(buildType: 'release',
                arch:      'arm64',
                notifyTo:  '@NOTIFY_EMAIL@')       // filled in from site.conf by scripts/create-job.sh
}
